const navigateEndpoint = (apiResourceId) => {
  document.location.hash = apiResourceId;
};

let shouldPatch = false;
let _setConfig = null;
let isApiMaticPortalReady = false;

const patchURLAndPlayground = async ({ baseUrl, accessToken }) => {
  // find the configure button element
  const configButtonElement = await getElementByIdAsync('code-config-button');
  if (!configButtonElement) return;
  configButtonElement.click(); // programatically click on configure button
  // Get all Form elements to control flickering the configuration form
  const formElements = document.querySelectorAll('form');
  const formElement = formElements[formElements.length - 1]?.parentElement;
  if (!formElement) return;
  formElement.style.display = 'none';
  configButtonElement.style.display = 'block';
  setTimeout(() => {
    // find the input element for to update base_url
    const inputElement = document.querySelector('input[label="base-url"]');
    if (!inputElement) return;
    const event = new Event('input', { bubbles: true }); // create an input event to update base_url
    const previousValue = inputElement.value;
    inputElement.value = baseUrl; // setup host and port url to input elment
    // eslint-disable-next-line no-underscore-dangle
    inputElement._valueTracker.setValue(previousValue);
    inputElement.dispatchEvent(event); // dispatch input elment
    inputElement.focus();
    const accesTokenInputElement = document.querySelector(
      'input[label="AccessToken"]'
    );
    if (!accesTokenInputElement) return;
    const accessTokenEvent = new Event('input', { bubbles: true }); // create an input event to update accesstoken
    const accessTokenPreviousValue = accesTokenInputElement.value;
    accesTokenInputElement.value = accessToken; // set it up access token get from api
    // eslint-disable-next-line no-underscore-dangle
    accesTokenInputElement._valueTracker.setValue(accessTokenPreviousValue);
    accesTokenInputElement.dispatchEvent(accessTokenEvent); // dispatch access token input elment
    accesTokenInputElement.focus();
    // to hide configure form finding titleElement and clicking programatically
    const titleElement = document.getElementsByClassName('sc-kEjbQP');
    if (!titleElement || titleElement.length === 0) return;
    titleElement[0].click();
    shouldPatch = false;
  });
};

const channel = new MessageChannel();
let playgroundConfig = {};

function getElementByIdAsync(id) {
  let maxTime = 2000;
  const STEP = 16;
  return new Promise((resolve) => {
    const interval = setInterval(() => {
      const element = document.getElementById(id);
      maxTime -= STEP;
      if (element || maxTime <= 0) {
        clearInterval(interval);
        resolve(element);
      }
    }, STEP);
  });
}

document.getElementsByClassName('portal-header')[0].style.display = 'none';

const getQueryParam = (name) => {
  const [beforeHash] = window.location.href.split('#');
  const pairs = beforeHash.split(/[?&]/).slice(1).join('&');
  return new URLSearchParams(pairs).get(name);
};

const EMBED_CONFIG_EVENT = 'updateEmbedConfig';

const parseBoolean = (value) => value === 'true';

const EMBED_CONFIG_SCHEMA = {
  isDarkMode: {
    param: 'isDarkMode',
    parse: parseBoolean,
    defaultValue: null,
    apply: (value) => {
      if (value === null || !isApiMaticPortalReady) return;
      if (window.APIMaticDevPortal && window.APIMaticDevPortal.setThemeMode) {
        window.APIMaticDevPortal.setThemeMode(value ? 'dark' : 'light');
      }
    },
  },
  isTopNavbar: {
    param: 'isTopNavbar',
    parse: parseBoolean,
    defaultValue: false,
    apply: (value) => {
      if (value) {
        document.documentElement.dataset.tsTopNavbar = '1';
      } else {
        delete document.documentElement.dataset.tsTopNavbar;
      }
    },
  },
};

const EMBED_CONFIG_KEYS = Object.keys(EMBED_CONFIG_SCHEMA);

const embedConfig = {};

const setEmbedConfig = (update) => {
  EMBED_CONFIG_KEYS.forEach((key) => {
    if (!(key in update) || embedConfig[key] === update[key]) return;
    embedConfig[key] = update[key];
    EMBED_CONFIG_SCHEMA[key].apply(update[key]);
  });
};

const applyEmbedConfig = () => {
  EMBED_CONFIG_KEYS.forEach((key) =>
    EMBED_CONFIG_SCHEMA[key].apply(embedConfig[key])
  );
};

const getEmbedConfigFromUrl = () =>
  EMBED_CONFIG_KEYS.reduce((config, key) => {
    const { param, parse, defaultValue } = EMBED_CONFIG_SCHEMA[key];
    const value = getQueryParam(param);
    return { ...config, [key]: value === null ? defaultValue : parse(value) };
  }, {});

setEmbedConfig(getEmbedConfigFromUrl());

document.addEventListener(
  'click',
  (event) => {
    const nav = document.getElementById('left-navbar-parent');
    if (!nav || !event.target.closest) return;
    if (event.target.closest('[data-testid="menu-select"]')) {
      nav.toggleAttribute('data-menu-open');
      return;
    }
    if (
      event.target.closest('#outsideClickWrapper') &&
      !event.target.closest('a[href]')
    ) {
      return;
    }
    nav.removeAttribute('data-menu-open');
  },
  true,
);

const setAPIMaticPortalConfig = () => {
  APIMaticDevPortal.ready(({ setConfig }) => {
    isApiMaticPortalReady = true;
    _setConfig = setConfig;
    applyEmbedConfig();
    document.documentElement.dataset.restApiPlaygroundReady = '1';
    window.parent.postMessage({ type: 'api-playground-ready' }, '*', [
      channel.port2,
    ]);
  });
};

const setPlaygroundConfig = ({ baseUrl, accessToken }) => {
  if(isApiMaticPortalReady) {
    _setConfig((defaultConfig) => {
      return {
        // ...defaultConfig,
        showFullCode: false,   
        auth: {
          bearerAuth: {
            AccessToken: accessToken,
          },
        },
        config: {
          // ...defaultConfig.config,
          "base-url": baseUrl,
        },
        environment: "production",
      };
    });
  }
};

/** setting APIMatic Portal */
setAPIMaticPortalConfig();

window.addEventListener('hashchange', (e) => {
  if (!shouldPatch) {
    return;
  }
  const queryParams = window.location.href.split("#/")[1];
  window.parent.postMessage({ type: "url-change", data: queryParams }, "*");
  setPlaygroundConfig(playgroundConfig);
});

window.addEventListener('message', (event) => {
  if (event.data?.type === 'api-playground-config') {
    shouldPatch = true;
    playgroundConfig = event.data;
    setPlaygroundConfig(playgroundConfig);
    if (playgroundConfig.apiResourceId) {
      navigateEndpoint(playgroundConfig.apiResourceId);
    }
  } else if (event.data?.type === EMBED_CONFIG_EVENT) {
    setEmbedConfig(event.data?.data || {});
  }
});

window.test = (config) => {
  setPlaygroundConfig(playgroundConfig);
};

// Start the "API Configurations" panel collapsed (still user-expandable).
// Its open/closed state is React-controlled, so CSS can't set the initial
// state — we click the toggle once on first render. The dataset flag means we
// never re-collapse a section the user has chosen to open.
new MutationObserver(() => {
  const toggle = document.querySelector(
    '[data-testid="config-section"] [aria-label="Toggle section"][aria-expanded="true"]',
  );
  if (toggle && !toggle.dataset.tsCollapsed) {
    toggle.dataset.tsCollapsed = '1';
    toggle.click();
  }
}).observe(document.documentElement, { childList: true, subtree: true });
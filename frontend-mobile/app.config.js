import 'dotenv/config';
import baseConfig from './app.json';
import { withAndroidManifest } from '@expo/config-plugins';

const apiKey = process.env.GOOGLE_MAPS_API_KEY ?? '';

function withGoogleMapsApiKey(config) {
  return withAndroidManifest(config, (c) => {
    const mainApp = c.modResults.manifest.application?.[0];
    if (mainApp) {
      if (!mainApp['meta-data']) mainApp['meta-data'] = [];
      mainApp['meta-data'] = mainApp['meta-data'].filter(
        (item) => item.$?.['android:name'] !== 'com.google.android.geo.API_KEY',
      );
      mainApp['meta-data'].push({
        $: {
          'android:name': 'com.google.android.geo.API_KEY',
          'android:value': apiKey,
        },
      });
    }
    return c;
  });
}

export default withGoogleMapsApiKey({
  ...baseConfig,
  expo: {
    ...baseConfig.expo,
    ios: {
      ...baseConfig.expo.ios,
      config: {
        googleMapsApiKey: apiKey,
      },
    },
    android: {
      ...baseConfig.expo.android,
    },
  },
});
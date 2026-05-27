import React, { useState } from 'react';
import { SafeAreaProvider, SafeAreaView } from 'react-native-safe-area-context';
import { StatusBar, StyleSheet, Text, TouchableOpacity, View } from 'react-native';

import HomeScreen from './src/screens/HomeScreen';
import MapScreen from './src/screens/MapScreen';
import ContentScreen from './src/screens/ContentScreen';

type Tab = 'home' | 'map' | 'content';

export default function App() {
  const [tab, setTab] = useState<Tab>('home');

  function renderScreen() {
    if (tab === 'home') return <HomeScreen onNavigate={setTab} />;
    if (tab === 'map') return <MapScreen />;
    return <ContentScreen />;
  }

  return (
    <SafeAreaProvider>
      <SafeAreaView style={styles.root}>
        <StatusBar barStyle="dark-content" />
        <View style={styles.body}>{renderScreen()}</View>
        <View style={styles.tabBar}>
          <BottomTab label="Hjem" active={tab === 'home'} onPress={() => setTab('home')} />
          <BottomTab label="Kort" active={tab === 'map'} onPress={() => setTab('map')} />
          <BottomTab label="Content" active={tab === 'content'} onPress={() => setTab('content')} />
        </View>
      </SafeAreaView>
    </SafeAreaProvider>
  );
}

function BottomTab({ label, active, onPress }: { label: string; active: boolean; onPress: () => void }) {
  return (
    <TouchableOpacity style={styles.tab} onPress={onPress}>
      <Text style={[styles.tabText, active && styles.tabTextActive]}>{label}</Text>
    </TouchableOpacity>
  );
}

const styles = StyleSheet.create({
  root: { flex: 1, backgroundColor: 'white' },
  body: { flex: 1 },
  tabBar: {
    flexDirection: 'row',
    borderTopWidth: 1,
    borderTopColor: '#e5e7eb',
    backgroundColor: 'white',
  },
  tab: { flex: 1, paddingVertical: 14, alignItems: 'center' },
  tabText: { fontSize: 14, color: '#6b7280', fontWeight: '600' },
  tabTextActive: { color: '#0ea5e9' },
});

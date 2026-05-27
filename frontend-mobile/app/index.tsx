import { router } from 'expo-router';
import HomeScreen from '../src/screens/HomeScreen';

export default function Home() {
  return (
    <HomeScreen
      onNavigate={(tab) => router.push(tab === 'map' ? '/map' : '/content')}
    />
  );
}
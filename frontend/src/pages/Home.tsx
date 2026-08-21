import { Navigate } from 'react-router-dom'
import { usePerfilStore } from '@/store/perfilStore'

export function Home() {
  const { perfilAtivo } = usePerfilStore()

  const rotasPorPerfil: Record<string, string> = {
    GARCOM: '/garcom/mesas',
    COZINHA: '/cozinha/pedidos',
    CAIXA: '/caixa/pedidos',
    ADMIN: '/admin/produtos',
  }

  return <Navigate to={rotasPorPerfil[perfilAtivo]} replace />
}

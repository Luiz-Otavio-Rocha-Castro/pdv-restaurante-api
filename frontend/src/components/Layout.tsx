import { Outlet, Link, useLocation } from 'react-router-dom'
import { usePerfilStore } from '@/store/perfilStore'
import { Perfil } from '@/types'
import { cn } from '@/lib/utils'

const perfilRotas: Record<Perfil, { label: string; path: string }[]> = {
  GARCOM: [
    { label: 'Mesas', path: '/garcom/mesas' },
    { label: 'Novo Pedido', path: '/garcom/novo-pedido' },
  ],
  COZINHA: [
    { label: 'Pedidos', path: '/cozinha/pedidos' },
  ],
  CAIXA: [
    { label: 'Pedidos', path: '/caixa/pedidos' },
    { label: 'Novo Pedido Balcão', path: '/caixa/novo-pedido' },
  ],
  ADMIN: [
    { label: 'Produtos', path: '/admin/produtos' },
    { label: 'Insumos', path: '/admin/insumos' },
    { label: 'Fichas Técnicas', path: '/admin/fichas-tecnicas' },
    { label: 'Mesas', path: '/admin/mesas' },
    { label: 'Usuários', path: '/admin/usuarios' },
    { label: 'Estoque Baixo', path: '/admin/estoque-baixo' },
  ],
}

const perfis: Perfil[] = ['GARCOM', 'COZINHA', 'CAIXA', 'ADMIN']

export function Layout() {
  const { perfilAtivo, setPerfil } = usePerfilStore()
  const location = useLocation()
  const rotas = perfilRotas[perfilAtivo]

  return (
    <div className="min-h-screen flex flex-col">
      <header className="border-b bg-card">
        <div className="container mx-auto px-4 h-14 flex items-center justify-between">
          <Link to="/" className="font-bold text-lg">
            PDV Restaurante
          </Link>

          <div className="flex items-center gap-4">
            <span className="text-sm text-muted-foreground">Perfil:</span>
            <div className="flex gap-1">
              {perfis.map((perfil) => (
                <button
                  key={perfil}
                  onClick={() => setPerfil(perfil)}
                  className={cn(
                    "px-3 py-1 rounded-md text-sm font-medium transition-colors",
                    perfilAtivo === perfil
                      ? "bg-primary text-primary-foreground"
                      : "bg-secondary text-secondary-foreground hover:bg-secondary/80"
                  )}
                >
                  {perfil}
                </button>
              ))}
            </div>
          </div>
        </div>
      </header>

      <div className="flex flex-1">
        <aside className="w-56 border-r bg-card p-4">
          <nav className="space-y-1">
            {rotas.map((rota) => (
              <Link
                key={rota.path}
                to={rota.path}
                className={cn(
                  "block px-3 py-2 rounded-md text-sm font-medium transition-colors",
                  location.pathname === rota.path
                    ? "bg-primary text-primary-foreground"
                    : "text-muted-foreground hover:bg-muted hover:text-foreground"
                )}
              >
                {rota.label}
              </Link>
            ))}
          </nav>
        </aside>

        <main className="flex-1 p-6">
          <Outlet />
        </main>
      </div>
    </div>
  )
}

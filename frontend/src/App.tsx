import { BrowserRouter, Routes, Route } from 'react-router-dom'
import { Layout } from '@/components/Layout'
import { Home } from '@/pages/Home'
import { ListaMesas } from '@/features/mesa/ListaMesas'
import { NovoPedidoGarcom } from '@/features/pedido/NovoPedidoGarcom'
import { PedidosCozinha } from '@/features/pedido/PedidosCozinha'
import { PedidosCaixa } from '@/features/pedido/PedidosCaixa'
import { NovoPedidoCaixa } from '@/features/pedido/NovoPedidoCaixa'
import { FecharPedido } from '@/features/pedido/FecharPedido'
import { ProdutosAdmin } from '@/features/produto/ProdutosAdmin'
import { InsumosAdmin } from '@/features/insumo/InsumosAdmin'
import { EstoqueBaixo } from '@/features/insumo/EstoqueBaixo'
import { FichasTecnicasAdmin } from '@/features/fichaTecnica/FichasTecnicasAdmin'
import { MesasAdmin } from '@/features/mesa/MesasAdmin'
import { UsuariosAdmin } from '@/features/usuario/UsuariosAdmin'

export function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route element={<Layout />}>
          <Route path="/" element={<Home />} />

          <Route path="/garcom/mesas" element={<ListaMesas />} />
          <Route path="/garcom/novo-pedido" element={<NovoPedidoGarcom />} />

          <Route path="/cozinha/pedidos" element={<PedidosCozinha />} />

          <Route path="/caixa/pedidos" element={<PedidosCaixa />} />
          <Route path="/caixa/novo-pedido" element={<NovoPedidoCaixa />} />
          <Route path="/caixa/fechar-pedido" element={<FecharPedido />} />

          <Route path="/admin/produtos" element={<ProdutosAdmin />} />
          <Route path="/admin/insumos" element={<InsumosAdmin />} />
          <Route path="/admin/fichas-tecnicas" element={<FichasTecnicasAdmin />} />
          <Route path="/admin/mesas" element={<MesasAdmin />} />
          <Route path="/admin/usuarios" element={<UsuariosAdmin />} />
          <Route path="/admin/estoque-baixo" element={<EstoqueBaixo />} />
        </Route>
      </Routes>
    </BrowserRouter>
  )
}

import { Usuario, Mesa, Produto, Insumo, FichaTecnica, Pedido, ItemPedido, MovimentacaoEstoque } from '@/types'

export const mockUsuarios: Usuario[] = [
  { id: 1, login: 'joao.garcom', perfil: 'GARCOM' },
  { id: 2, login: 'maria.cozinha', perfil: 'COZINHA' },
  { id: 3, login: 'pedro.caixa', perfil: 'CAIXA' },
  { id: 4, login: 'ana.admin', perfil: 'ADMIN' },
]

export const mockMesas: Mesa[] = [
  { id: 1, statusMesa: 'LIVRE' },
  { id: 2, statusMesa: 'OCUPADA' },
  { id: 3, statusMesa: 'LIVRE' },
  { id: 4, statusMesa: 'OCUPADA' },
  { id: 5, statusMesa: 'LIVRE' },
  { id: 6, statusMesa: 'LIVRE' },
]

export const mockProdutos: Produto[] = [
  { id: 1, nome: 'Pizza Margherita', custo: 45.90, categoria: 'Pizzas' },
  { id: 2, nome: 'Pizza Calabresa', custo: 42.90, categoria: 'Pizzas' },
  { id: 3, nome: 'Hamburger Artesanal', custo: 38.90, categoria: 'Lanches' },
  { id: 4, nome: 'Batata Frita', custo: 18.90, categoria: 'Acompanhamentos' },
  { id: 5, nome: 'Refrigerante Lata', custo: 6.90, categoria: 'Bebidas' },
  { id: 6, nome: 'Suco Natural', custo: 12.90, categoria: 'Bebidas' },
  { id: 7, nome: 'Espaguete à Bolonhesa', custo: 32.90, categoria: 'Massas' },
  { id: 8, nome: 'Salada Caesar', custo: 28.90, categoria: 'Saladas' },
  { id: 9, nome: 'Porção de Onion Rings', custo: 22.90, categoria: 'Acompanhamentos' },
  { id: 10, nome: 'Milkshake', custo: 16.90, categoria: 'Bebidas' },
]

export const mockInsumos: Insumo[] = [
  { id: 1, nome: 'Farinha de Trigo', quantidadeAtual: 25, quantidadeMinima: 10, unidadeMedida: 'kg' },
  { id: 2, nome: 'Molho de Tomate', quantidadeAtual: 15, quantidadeMinima: 5, unidadeMedida: 'l' },
  { id: 3, nome: 'Queijo Mussarela', quantidadeAtual: 8, quantidadeMinima: 5, unidadeMedida: 'kg' },
  { id: 4, nome: 'Calabresa', quantidadeAtual: 3, quantidadeMinima: 5, unidadeMedida: 'kg' },
  { id: 5, nome: 'Carne Moída', quantidadeAtual: 12, quantidadeMinima: 8, unidadeMedida: 'kg' },
  { id: 6, nome: 'Batata', quantidadeAtual: 20, quantidadeMinima: 10, unidadeMedida: 'kg' },
  { id: 7, nome: 'Refrigerante 2L', quantidadeAtual: 30, quantidadeMinima: 15, unidadeMedida: 'un' },
  { id: 8, nome: 'Leite', quantidadeAtual: 10, quantidadeMinima: 5, unidadeMedida: 'l' },
  { id: 9, nome: 'Frango', quantidadeAtual: 6, quantidadeMinima: 4, unidadeMedida: 'kg' },
  { id: 10, nome: 'Alface', quantidadeAtual: 2, quantidadeMinima: 3, unidadeMedida: 'kg' },
]

export const mockFichasTecnicas: FichaTecnica[] = [
  { id: 1, idProduto: 1, idInsumo: 1, qntdInsumo: 0.3 },
  { id: 2, idProduto: 1, idInsumo: 2, qntdInsumo: 0.15 },
  { id: 3, idProduto: 1, idInsumo: 3, qntdInsumo: 0.2 },
  { id: 4, idProduto: 2, idInsumo: 1, qntdInsumo: 0.3 },
  { id: 5, idProduto: 2, idInsumo: 4, qntdInsumo: 0.15 },
  { id: 6, idProduto: 3, idInsumo: 5, qntdInsumo: 0.2 },
  { id: 7, idProduto: 4, idInsumo: 6, qntdInsumo: 0.3 },
  { id: 8, idProduto: 7, idInsumo: 1, qntdInsumo: 0.25 },
  { id: 9, idProduto: 8, idInsumo: 10, qntdInsumo: 0.1 },
]

export const mockPedidos: Pedido[] = [
  {
    id: 1,
    idMesa: 2,
    idUsuario: 1,
    hora: new Date('2026-08-21T19:30:00'),
    valorTotal: 88.80,
    status: 'EM_PREPARO',
    formaDePag: null,
    troco: null,
    valorPago: null,
  },
  {
    id: 2,
    idMesa: 4,
    idUsuario: 1,
    hora: new Date('2026-08-21T19:45:00'),
    valorTotal: 57.80,
    status: 'ABERTO',
    formaDePag: null,
    troco: null,
    valorPago: null,
  },
]

export const mockItensPedido: ItemPedido[] = [
  { id: 1, idPedido: 1, idProduto: 1, quantidade: 1, valor: 45.90, status: 'EM_PREPARO' },
  { id: 2, idPedido: 1, idProduto: 3, quantidade: 1, valor: 38.90, status: 'PENDENTE' },
  { id: 3, idPedido: 1, idProduto: 5, quantidade: 1, valor: 6.90, status: 'PRONTO' },
  { id: 4, idPedido: 2, idProduto: 2, quantidade: 1, valor: 42.90, status: 'PENDENTE' },
  { id: 5, idPedido: 2, idProduto: 4, quantidade: 1, valor: 18.90, status: 'PENDENTE' },
]

export const mockMovimentacoes: MovimentacaoEstoque[] = [
  { id: 1, idInsumo: 1, data: new Date('2026-08-20T10:00:00'), quantidade: 10, tipo: 'ENTRADA' },
  { id: 2, idInsumo: 4, data: new Date('2026-08-20T14:00:00'), quantidade: 5, tipo: 'SAIDA' },
  { id: 3, idInsumo: 10, data: new Date('2026-08-21T09:00:00'), quantidade: 3, tipo: 'ENTRADA' },
]

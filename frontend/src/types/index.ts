export type Perfil = 'GARCOM' | 'COZINHA' | 'CAIXA' | 'ADMIN'

export type StatusMesa = 'LIVRE' | 'OCUPADA'

export type StatusPedido = 'ABERTO' | 'EM_PREPARO' | 'ENTREGUE' | 'PAGO'

export type FormaDePag = 'DINHEIRO' | 'PIX' | 'CARTAO'

export type StatusItemPedido = 'PENDENTE' | 'EM_PREPARO' | 'PRONTO'

export type TipoMovimentacao = 'ENTRADA' | 'SAIDA'

export interface Usuario {
  id: number
  login: string
  perfil: Perfil
}

export interface Mesa {
  id: number
  statusMesa: StatusMesa
}

export interface Produto {
  id: number
  nome: string
  custo: number
  categoria: string
}

export interface Insumo {
  id: number
  nome: string
  quantidadeAtual: number
  quantidadeMinima: number
  unidadeMedida: string
}

export interface FichaTecnica {
  id: number
  idProduto: number
  idInsumo: number
  qntdInsumo: number
}

export interface ItemPedido {
  id: number
  idPedido: number
  idProduto: number
  quantidade: number
  valor: number
  status: StatusItemPedido
}

export interface Pedido {
  id: number
  idMesa: number | null
  idUsuario: number
  hora: Date
  valorTotal: number
  status: StatusPedido
  formaDePag: FormaDePag | null
  troco: number | null
  valorPago: number | null
}

export interface MovimentacaoEstoque {
  id: number
  idInsumo: number
  data: Date
  quantidade: number
  tipo: TipoMovimentacao
}

import { Pedido, ItemPedido } from '@/types'
import { mockPedidos, mockItensPedido } from '@/mocks/data'

const delay = (ms: number = 300) => new Promise(resolve => setTimeout(resolve, ms))

let pedidos = [...mockPedidos]
let itensPedido = [...mockItensPedido]

export async function listarPedidos(): Promise<Pedido[]> {
  await delay()
  return [...pedidos]
}

export async function buscarPedidoPorId(id: number): Promise<Pedido> {
  await delay()
  const pedido = pedidos.find(p => p.id === id)
  if (!pedido) throw new Error('Pedido não encontrado')
  return { ...pedido }
}

export async function criarPedido(pedido: Omit<Pedido, 'id'>): Promise<Pedido> {
  await delay()
  const novo = { ...pedido, id: Math.max(...pedidos.map(p => p.id)) + 1 }
  pedidos.push(novo)
  return { ...novo }
}

export async function atualizarPedido(id: number, dados: Partial<Pedido>): Promise<Pedido> {
  await delay()
  const index = pedidos.findIndex(p => p.id === id)
  if (index === -1) throw new Error('Pedido não encontrado')
  pedidos[index] = { ...pedidos[index], ...dados }
  return { ...pedidos[index] }
}

export async function excluirPedido(id: number): Promise<void> {
  await delay()
  pedidos = pedidos.filter(p => p.id !== id)
  itensPedido = itensPedido.filter(i => i.idPedido !== id)
}

export async function listarItensPorPedido(idPedido: number): Promise<ItemPedido[]> {
  await delay()
  return itensPedido.filter(i => i.idPedido === idPedido)
}

export async function criarItemPedido(item: Omit<ItemPedido, 'id'>): Promise<ItemPedido> {
  await delay()
  const novo = { ...item, id: Math.max(...itensPedido.map(i => i.id)) + 1 }
  itensPedido.push(novo)
  return { ...novo }
}

export async function atualizarItemPedido(id: number, dados: Partial<ItemPedido>): Promise<ItemPedido> {
  await delay()
  const index = itensPedido.findIndex(i => i.id === id)
  if (index === -1) throw new Error('Item não encontrado')
  itensPedido[index] = { ...itensPedido[index], ...dados }
  return { ...itensPedido[index] }
}

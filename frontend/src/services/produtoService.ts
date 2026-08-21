import { Produto } from '@/types'
import { mockProdutos } from '@/mocks/data'

const delay = (ms: number = 300) => new Promise(resolve => setTimeout(resolve, ms))

let produtos = [...mockProdutos]

export async function listarProdutos(): Promise<Produto[]> {
  await delay()
  return [...produtos]
}

export async function buscarProdutoPorId(id: number): Promise<Produto> {
  await delay()
  const produto = produtos.find(p => p.id === id)
  if (!produto) throw new Error('Produto não encontrado')
  return { ...produto }
}

export async function criarProduto(produto: Omit<Produto, 'id'>): Promise<Produto> {
  await delay()
  const novo = { ...produto, id: Math.max(...produtos.map(p => p.id)) + 1 }
  produtos.push(novo)
  return { ...novo }
}

export async function atualizarProduto(id: number, dados: Partial<Produto>): Promise<Produto> {
  await delay()
  const index = produtos.findIndex(p => p.id === id)
  if (index === -1) throw new Error('Produto não encontrado')
  produtos[index] = { ...produtos[index], ...dados }
  return { ...produtos[index] }
}

export async function excluirProduto(id: number): Promise<void> {
  await delay()
  produtos = produtos.filter(p => p.id !== id)
}

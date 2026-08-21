import { MovimentacaoEstoque } from '@/types'
import { mockMovimentacoes } from '@/mocks/data'

const delay = (ms: number = 300) => new Promise(resolve => setTimeout(resolve, ms))

let movimentacoes = [...mockMovimentacoes]

export async function listarMovimentacoes(): Promise<MovimentacaoEstoque[]> {
  await delay()
  return [...movimentacoes]
}

export async function criarMovimentacao(mov: Omit<MovimentacaoEstoque, 'id'>): Promise<MovimentacaoEstoque> {
  await delay()
  const nova = { ...mov, id: Math.max(...movimentacoes.map(m => m.id)) + 1 }
  movimentacoes.push(nova)
  return { ...nova }
}

export async function excluirMovimentacao(id: number): Promise<void> {
  await delay()
  movimentacoes = movimentacoes.filter(m => m.id !== id)
}

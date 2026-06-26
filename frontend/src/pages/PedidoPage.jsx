import { useEffect, useMemo, useState } from "react";
import { confirmarPedido, listarPedidos } from "../services/pedidoService";
import { Alert, Button, Card, Container, Table } from "react-bootstrap";

export default function PedidoPage() {
  const [pedidos, setPedidos] = useState([]);
  const [carrinho, setCarrinho] = useState([]);
  const [mensagem, setMensagem] = useState("");

  useEffect(() => {
    listarPedidos().then(setPedidos).catch(() => setPedidos([]));
    const carrinhoLocal = JSON.parse(localStorage.getItem("carrinho") || "[]");
    setCarrinho(carrinhoLocal);
  }, []);

  const totalPedidos = useMemo(
    () =>
      pedidos.reduce(
        (acc, pedido) => acc + (pedido.total || 0),
        0
      ),
    [pedidos]
  );

  const totalCarrinho = useMemo(
    () =>
      carrinho.reduce(
        (acc, item) => acc + Number(item.produto.preco) * item.quantidade,
        0
      ),
    [carrinho]
  );

  const confirmar = async () => {
    const usuario = JSON.parse(localStorage.getItem("usuario") || "null");
    if (!usuario?.id) {
      setMensagem("Faça login novamente.");
      return;
    }
    if (carrinho.length === 0) {
      setMensagem("Adicione produtos ao carrinho.");
      return;
    }
    await confirmarPedido({
      usuarioId: usuario.id,
      itens: carrinho.map((item) => ({
        produtoId: item.produto.id,
        quantidade: item.quantidade
      }))
    });
    localStorage.removeItem("carrinho");
    setCarrinho([]);
    setMensagem("Pedido confirmado com sucesso.");
    const atualizados = await listarPedidos();
    setPedidos(atualizados);
  };

  return (
    <Container className="py-4">
      <div className="d-flex justify-content-between align-items-center mb-3">
        <h1 className="h4 mb-0">Pedidos</h1>
        <Button href="/menu" variant="outline-primary">Voltar ao cardápio</Button>
      </div>
      {mensagem && <Alert variant="success">{mensagem}</Alert>}
      <Card className="mb-4">
        <Card.Body>
          <h2 className="h6">Carrinho</h2>
          <Table responsive>
            <thead>
              <tr>
                <th>Produto</th>
                <th>Qtd</th>
                <th>Subtotal</th>
              </tr>
            </thead>
            <tbody>
              {carrinho.map((item) => (
                <tr key={item.produto.id}>
                  <td>{item.produto.nome}</td>
                  <td>{item.quantidade}</td>
                  <td>R$ {(Number(item.produto.preco) * item.quantidade).toFixed(2)}</td>
                </tr>
              ))}
            </tbody>
          </Table>
          <div className="d-flex justify-content-between align-items-center">
            <strong>Total: R$ {totalCarrinho.toFixed(2)}</strong>
            <Button onClick={confirmar} disabled={carrinho.length === 0}>Confirmar pedido</Button>
          </div>
        </Card.Body>
      </Card>
      <Card>
        <Card.Body>
          <Table responsive>
            <thead>
              <tr>
                <th>ID</th>
                <th>Status</th>
                <th>Total</th>
              </tr>
            </thead>
            <tbody>
              {pedidos.map((pedido) => (
                <tr key={pedido.id}>
                  <td>{pedido.id}</td>
                  <td>{pedido.status}</td>
                  <td>R$ {Number(pedido.total || 0).toFixed(2)}</td>
                </tr>
              ))}
            </tbody>
          </Table>
          <div className="text-end fw-semibold">Total acumulado: R$ {totalPedidos.toFixed(2)}</div>
        </Card.Body>
      </Card>
    </Container>
  );
}

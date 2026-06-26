import { useEffect, useMemo, useState } from "react";
import { useNavigate } from "react-router-dom";
import { listarProdutos } from "../services/pedidoService";
import { Button, Card, Col, Container, Row, Badge } from "react-bootstrap";

export default function MenuPage() {
  const [produtos, setProdutos] = useState([]);
  const [carrinho, setCarrinho] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {
    listarProdutos().then(setProdutos).catch(() => setProdutos([]));
  }, []);

  const adicionar = (produto) => {
    setCarrinho((atual) => {
      const existente = atual.find((item) => item.produto.id === produto.id);
      const novoCarrinho = existente
        ? atual.map((item) =>
            item.produto.id === produto.id ? { ...item, quantidade: item.quantidade + 1 } : item
          )
        : [...atual, { produto, quantidade: 1 }];
      localStorage.setItem("carrinho", JSON.stringify(novoCarrinho));
      return novoCarrinho;
    });
  };

  const usuario = useMemo(() => {
    const raw = localStorage.getItem("usuario");
    return raw ? JSON.parse(raw) : null;
  }, []);

  return (
    <Container className="py-4">
      <div className="d-flex justify-content-between align-items-center mb-4">
        <div>
          <h1 className="h4 mb-1">Cardápio</h1>
          <div className="text-muted">{usuario?.nome || "Cliente"}</div>
        </div>
        <Button onClick={() => navigate("/pedido")}>
          Ver pedido <Badge bg="light" text="dark">{carrinho.length}</Badge>
        </Button>
      </div>
      <Row xs={1} md={2} lg={3} className="g-3">
        {produtos.map((produto) => (
          <Col key={produto.id}>
            <Card className="h-100">
              <Card.Body>
                <Card.Title>{produto.nome}</Card.Title>
                <Card.Text>{produto.descricao}</Card.Text>
                <strong>R$ {Number(produto.preco).toFixed(2)}</strong>
                <div className="mt-3">
                  <Button size="sm" onClick={() => adicionar(produto)}>Adicionar</Button>
                </div>
              </Card.Body>
            </Card>
          </Col>
        ))}
      </Row>
    </Container>
  );
}

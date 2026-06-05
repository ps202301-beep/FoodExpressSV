<?php
include 'conexion.php';

$sql = "SELECT p.*, r.nombre AS restaurante
        FROM pedidos p
        INNER JOIN restaurantes r ON p.id_restaurante = r.id_restaurante
        ORDER BY p.fecha DESC";

$resultado = mysqli_query($conexion, $sql);

$pedidos = [];

while ($fila = mysqli_fetch_assoc($resultado)) {
    $pedidos[] = $fila;
}

echo json_encode($pedidos);
?>
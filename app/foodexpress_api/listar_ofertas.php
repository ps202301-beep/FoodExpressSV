<?php
include 'conexion.php';

$sql = "SELECT o.*, r.nombre AS restaurante
        FROM ofertas o
        INNER JOIN restaurantes r ON o.id_restaurante = r.id_restaurante";

$resultado = mysqli_query($conexion, $sql);

$ofertas = [];

while ($fila = mysqli_fetch_assoc($resultado)) {
    $ofertas[] = $fila;
}

echo json_encode($ofertas);
?>
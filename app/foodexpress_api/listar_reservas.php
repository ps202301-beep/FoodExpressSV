<?php
include 'conexion.php';

$sql = "SELECT re.*, r.nombre AS restaurante
        FROM reservas re
        INNER JOIN restaurantes r ON re.id_restaurante = r.id_restaurante
        ORDER BY re.fecha_reserva DESC";

$resultado = mysqli_query($conexion, $sql);

$reservas = [];

while ($fila = mysqli_fetch_assoc($resultado)) {
    $reservas[] = $fila;
}

echo json_encode($reservas);
?>
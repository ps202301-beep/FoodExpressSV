<?php
include 'conexion.php';

$sql = "SELECT * FROM restaurantes";
$resultado = mysqli_query($conexion, $sql);

$restaurantes = [];

while ($fila = mysqli_fetch_assoc($resultado)) {
    $restaurantes[] = $fila;
}

echo json_encode($restaurantes);
?>
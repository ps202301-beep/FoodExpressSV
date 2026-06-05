<?php
include 'conexion.php';

$id_restaurante = $_GET['id_restaurante'];

$sql = "SELECT * FROM productos WHERE id_restaurante = $id_restaurante";
$resultado = mysqli_query($conexion, $sql);

$productos = [];

while ($fila = mysqli_fetch_assoc($resultado)) {
    $productos[] = $fila;
}

echo json_encode($productos);
?>
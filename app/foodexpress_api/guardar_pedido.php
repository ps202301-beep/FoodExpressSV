<?php
include 'conexion.php';

$id_usuario = $_POST['id_usuario'];
$id_restaurante = $_POST['id_restaurante'];
$direccion = $_POST['direccion_entrega'];
$telefono = $_POST['telefono'];
$total = $_POST['total'];

$sql = "INSERT INTO pedidos 
(id_usuario, id_restaurante, direccion_entrega, telefono, total)
VALUES
('$id_usuario', '$id_restaurante', '$direccion', '$telefono', '$total')";

if (mysqli_query($conexion, $sql)) {
    echo json_encode([
        "success" => true,
        "message" => "Pedido guardado correctamente"
    ]);
} else {
    echo json_encode([
        "success" => false,
        "message" => "Error: " . mysqli_error($conexion)
    ]);
}
?>
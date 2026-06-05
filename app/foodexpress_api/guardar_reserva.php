<?php
include 'conexion.php';

$id_usuario = $_POST['id_usuario'];
$id_restaurante = $_POST['id_restaurante'];
$fecha = $_POST['fecha_reserva'];
$hora = $_POST['hora_reserva'];
$personas = $_POST['cantidad_personas'];

$sql = "INSERT INTO reservas
(id_usuario, id_restaurante, fecha_reserva, hora_reserva, cantidad_personas)
VALUES
('$id_usuario', '$id_restaurante', '$fecha', '$hora', '$personas')";

if (mysqli_query($conexion, $sql)) {
    echo json_encode([
        "success" => true,
        "message" => "Reserva guardada correctamente"
    ]);
} else {
    echo json_encode([
        "success" => false,
        "message" => "Error: " . mysqli_error($conexion)
    ]);
}
?>
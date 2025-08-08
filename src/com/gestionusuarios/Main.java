package com.gestionusuarios;

public class Main {
    public static void main(String[] args) {
        IUserService userService = new UserServiceImpl();

        userService.addUser(new User("1", "Alberto"));
        userService.addUser(new User("2", "Maria"));
        userService.addUser(new User("3", "Juan"));

        System.out.println("Lista de usuarios:");
        userService.getAllUsers().forEach(System.out::println);

        System.out.println("\nBuscar usuario con ID 2:");
        System.out.println(userService.getUserById("2"));

        System.out.println("\nEliminar usuario con ID 1:");
        boolean removed = userService.removeUser("1");
        System.out.println("¿Usuario eliminado? " + removed);

        System.out.println("\nLista de usuarios actualizada:");
        userService.getAllUsers().forEach(System.out::println);
    }
}

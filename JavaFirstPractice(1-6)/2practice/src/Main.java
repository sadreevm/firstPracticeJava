void main() {
    Author author = new Author("Ivan", "ivan@mail.ru", 'M');

    System.out.println(author);

    System.out.println("Name is " + author.getName());
    System.out.println("Email is " + author.getEmail());
    System.out.println("Gender is " + author.getGender());

    author.setEmail("newIvan@yandex.ru");
    System.out.println("New email is " + author.getEmail());
}
package Java.Aninhadas; // Declara que esta interface pertence ao pacote Java.Aninhadas

public interface InterfaceExterna { // Interface externa que define o contrato para classes externas
    void metodoExterno(); // Método abstrato: toda classe que implementar esta interface deve definir metodoExterno()

    // Interface interna: define um contrato adicional dentro da interface externa
    interface InterfaceInterna {
        void metodoInterno(); // Método abstrato: toda classe que implementar InterfaceInterna deve definir metodoInterno()
    }
}

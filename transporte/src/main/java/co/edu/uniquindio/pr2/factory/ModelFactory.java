package co.edu.uniquindio.pr2.factory;

import co.edu.uniquindio.pr2.model.EmpresaTransporte;

public class ModelFactory {
    private static final ModelFactory INSTANCE = new ModelFactory();
    private final EmpresaTransporte empresaTransporte = new EmpresaTransporte();

    private ModelFactory(){}

    public static ModelFactory getInstance(){
        return INSTANCE;
    }

    public EmpresaTransporte getEmpresaTransporte(){
        return empresaTransporte;
    }
}

package uz.hojiakbar.functional_interface;

@FunctionalInterface
public interface MyTest <T, E>{

    E test(T num);

    private boolean m1(){
        return true;
    }
}

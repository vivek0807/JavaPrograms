package LLD.Behavorial;


interface StateContext{
 void initialState(Entity entity);
 void intermediateState(Entity entity);
 void finalState(Entity entity);
}

class Entity{

    String entityName;
    Integer id;
    StateContext stateContext;

    public Entity(String entityName, Integer id) {
        this.entityName = entityName;
        this.id = id;
        this.stateContext = new InitialStateProcess();
    }

    public void initialState(Entity entity) {

    }

    public void intermediateState(Entity entity) {
        System.out.println("Entity cannot reach intermediate state directly");
    }

    public void finalState(Entity entity) {
        System.out.println("Entity cannot reach final state directly");
    }
}


class InitialStateProcess implements StateContext{
    @Override
    public void initialState(Entity entity) {
        System.out.println("Docuemnt in initial state ..Setiing next state");
        entity.stateContext= new IntermediateStateProcess();
    }

    @Override
    public void intermediateState(Entity entity) {
        System.out.println("Entity cannot reach intermediate state directly");
    }

    @Override
    public void finalState(Entity entity) {
        System.out.println("Entity cannot reach final state directly");
    }
}

class IntermediateStateProcess implements StateContext{
    @Override
    public void initialState(Entity entity) {
        System.out.println("Document is in intermediate state Cant go back");
    }

    @Override
    public void intermediateState(Entity entity) {
        System.out.println("Document is in intermediate State setting for next state");
        entity.stateContext= new FinalStateContext();
    }

    @Override
    public void finalState(Entity entity) {
        System.out.println(" Doc is in intermediate state cant save");
    }
}

class FinalStateContext implements StateContext {

    @Override
    public void initialState(Entity entity) {
        System.out.println("Doc is in final state cant go back");
    }

    @Override
    public void intermediateState(Entity entity) {
        System.out.println("Entity is in intermediate state");
    }

    @Override
    public void finalState(Entity entity) {
        System.out.println("Entity has reached final state");
    }
}


public class StatePatternClient {
    static void main() {

        Entity entity = new Entity("New Entity",1);

    }
}

package LLD;

import java.util.*;

enum Status{

    DRAFT(0,"DRAFT"),
    SUBMITTED(1,"SUBMITTED"),
    APPROVED(2,"APPROVED"),
    LIVE(3,"LIVE"),
    REJECTED(Integer.MAX_VALUE,"REJECTED")
    ,CANCELLED(Integer.MAX_VALUE,"CANCELLED");

    int order;
    String value;

    static final Map<Status, Set<Status>>  ALLOWED_TRANSITION = new EnumMap<>(Status.class);
    static {

        ALLOWED_TRANSITION.put(DRAFT, EnumSet.of(SUBMITTED,CANCELLED));
        ALLOWED_TRANSITION.put(SUBMITTED, EnumSet.of(APPROVED,CANCELLED));
        ALLOWED_TRANSITION.put(APPROVED, EnumSet.of(LIVE,CANCELLED));
        ALLOWED_TRANSITION.put(LIVE, EnumSet.of(CANCELLED));
    }

    public boolean isTerminal()
    {
        return this.equals(LIVE)|| this.equals(CANCELLED);
    }

    Status(int order, String value) {
        this.order = order;
        this.value = value;
    }

    public int getOrder(Status status)
    {
        return status.order;
    }

    public String getValue(Status status) {
        return  status.value;
    }

    public boolean canTransitionTo( Status finalStatus){
        return ALLOWED_TRANSITION.get(this).contains(finalStatus);
    }
}


public class FiniteStateMachine {
    static void main() {

        Status status = Status.DRAFT;
        System.out.println("Is this a terminal operation "+status.isTerminal());
        System.out.println("Can Draft transition to Live "+status.canTransitionTo(Status.LIVE));
    }
}

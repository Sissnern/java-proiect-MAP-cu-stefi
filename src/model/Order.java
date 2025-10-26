package model;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private String Id;
    private String CostumerId;
    private String tableId;
    private String status;
    private List<OrderLine> orderLines;
    private List<OrderAssignment> assignments;
}

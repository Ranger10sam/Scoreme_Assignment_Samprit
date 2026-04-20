import java.util.*;

public class Task1 {
    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {
        // FIX: Initialize result list to avoid NullPointerException
        List<LoanAccount> result = new ArrayList<>();

        // FIX: Handle null input list
        if (accounts == null) {
            return result;
        }

        for (LoanAccount account : accounts) {
            // FIX: Check for null dueDate before comparing
            if (account.getDueDate() != null &&
                account.getDueDate().before(new Date())) {

                if (account.getOutstandingBalance() > 0) {
                    result.add(account);
                }
            }
        }
        return result;
    }
}

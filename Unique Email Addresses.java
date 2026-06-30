class Solution {
    public int numUniqueEmails(String[] emails) {
        HashSet<String> set=new HashSet<>();
        for(int i=0;i<emails.length;i++){
            String[] parts = emails[i].split("@");
            String local=parts[0];
            String domain=parts[1];
            int plus = local.indexOf('+');
            if (plus != -1) {
                local = local.substring(0, plus);
            }
            local = local.replace(".", "");
            String newEmail = local + "@" + domain;
            set.add(newEmail);
        }
        return set.size();
    }
}

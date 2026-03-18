
package com.mycompany.app;

import cz.vutbr.web.css.CSSFactory;
import cz.vutbr.web.css.StyleSheet;
import cz.vutbr.web.css.RuleBlock;
import cz.vutbr.web.css.RuleSet;
import cz.vutbr.web.css.Declaration;
import cz.vutbr.web.css.Term;

public class CssParseDemo {
    public static void main(String[] args) {
        String css = "body { color: red; font-size: 14px; } h1, h2 { margin: 0; padding: 0; }";
        try {
            // Parse CSS from a String (no base URL; if you have one you can pass a URL)
            StyleSheet sheet = CSSFactory.parseString(css, null);
            
            // Iterate over rule blocks
            for (int i = 0; i < sheet.size(); i++) {
                RuleBlock ruleBlock = sheet.get(i);
                
                if (ruleBlock instanceof RuleSet) {
                    RuleSet ruleSet = (RuleSet) ruleBlock;
                    
                    // Print selectors
                    System.out.println("Rule selectors:");
                    for (int s = 0; s < ruleSet.getSelectors().length; s++) {
                        System.out.println("  " + ruleSet.getSelectors()[s]);
                    }
                    
                    // Print declarations
                    System.out.println("Declarations:");
                    for (int d = 0; d < ruleSet.size(); d++) {
                        Declaration decl = ruleSet.get(d);
                        System.out.println("  Property: " + decl.getProperty());
                        // Value(s) of the declaration are a list of Term objects
                        for (int t = 0; t < decl.size(); t++) {
                            Term<?> term = decl.get(t);
                            System.out.println("    Term: " + term);
                        }
                    }
                    
                    System.out.println();
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
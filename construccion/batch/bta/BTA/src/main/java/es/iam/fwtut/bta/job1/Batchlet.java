
package es.iam.fwtut.bta.job1;

import javax.batch.api.AbstractBatchlet;
import javax.inject.Named;

@Named
public class Batchlet extends AbstractBatchlet {

    @Override
    public String process() {
        System.out.println("Running inside a batchlet");

        return "COMPLETED";
    }

}

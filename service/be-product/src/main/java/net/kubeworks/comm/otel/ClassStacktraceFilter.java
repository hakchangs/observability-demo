package net.kubeworks.comm.otel;

import io.opentelemetry.api.common.AttributeKey;
import io.opentelemetry.sdk.trace.ReadableSpan;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Predicate;

public class ClassStacktraceFilter implements Predicate<ReadableSpan> {

    private static final AttributeKey<String> NS = AttributeKey.stringKey("code.namespace");
    private static final AttributeKey<String> FN = AttributeKey.stringKey("code.function.name");
    private static final Logger log = LoggerFactory.getLogger(ClassStacktraceFilter.class);

    @Override
    public boolean test(ReadableSpan span) {
        String ns = span.getAttribute(NS);
        if (ns == null) {
            String fn = span.getAttribute(FN); // 신규 semconv: FQN.method
            ns = fn;
        }
        log.info("stacktrace filtering... ns={}, NS={}, FN={}", ns,
                span.getAttribute(NS), span.getAttribute(FN));
        return ns != null && ns.startsWith("net.kubeworks.");
    }
}

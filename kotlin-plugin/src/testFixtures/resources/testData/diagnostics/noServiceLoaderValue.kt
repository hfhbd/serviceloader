// RUN_PIPELINE_TILL: FRONTEND

package foo.bar

import io.github.hfhbd.serviceloader.ServiceLoader

@ServiceLoader(<!UNRESOLVED_REFERENCE!>Bar<!>::class)
class BarImpl : <!UNRESOLVED_REFERENCE!>Bar<!>

/* GENERATED_FIR_TAGS: classDeclaration, classReference */

.class public final LU2/t;
.super Lw2/c;
.source "SourceFile"

# interfaces
.implements LT2/g;


# instance fields
.field public final d:LT2/g;

.field public final e:Lu2/i;

.field public final f:I

.field public g:Lu2/i;

.field public h:Lu2/d;


# direct methods
.method public constructor <init>(LT2/g;Lu2/i;)V
    .locals 2

    sget-object v0, LU2/r;->d:LU2/r;

    sget-object v1, Lu2/j;->d:Lu2/j;

    invoke-direct {p0, v0, v1}, Lw2/c;-><init>(Lu2/d;Lu2/i;)V

    iput-object p1, p0, LU2/t;->d:LT2/g;

    iput-object p2, p0, LU2/t;->e:Lu2/i;

    const/4 p1, 0x0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    new-instance v0, LQ2/q;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LQ2/q;-><init>(I)V

    invoke-interface {p2, p1, v0}, Lu2/i;->A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    iput p1, p0, LU2/t;->f:I

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;
    .locals 1

    :try_start_0
    invoke-virtual {p0, p2, p1}, LU2/t;->i(Lu2/d;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :catchall_0
    move-exception p1

    new-instance v0, LU2/p;

    invoke-interface {p2}, Lu2/d;->getContext()Lu2/i;

    move-result-object p2

    invoke-direct {v0, p1, p2}, LU2/p;-><init>(Ljava/lang/Throwable;Lu2/i;)V

    iput-object v0, p0, LU2/t;->g:Lu2/i;

    throw p1
.end method

.method public final getCallerFrame()Lw2/d;
    .locals 2

    iget-object v0, p0, LU2/t;->h:Lu2/d;

    instance-of v1, v0, Lw2/d;

    if-eqz v1, :cond_0

    check-cast v0, Lw2/d;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public final getContext()Lu2/i;
    .locals 1

    iget-object v0, p0, LU2/t;->g:Lu2/i;

    if-nez v0, :cond_0

    sget-object v0, Lu2/j;->d:Lu2/j;

    :cond_0
    return-object v0
.end method

.method public final getStackTraceElement()Ljava/lang/StackTraceElement;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final i(Lu2/d;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    invoke-interface {p1}, Lu2/d;->getContext()Lu2/i;

    move-result-object v0

    invoke-static {v0}, LQ2/y;->g(Lu2/i;)V

    iget-object v1, p0, LU2/t;->g:Lu2/i;

    if-eq v1, v0, :cond_2

    instance-of v2, v1, LU2/p;

    if-nez v2, :cond_1

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    new-instance v2, LU2/w;

    invoke-direct {v2, p0}, LU2/w;-><init>(LU2/t;)V

    invoke-interface {v0, v1, v2}, Lu2/i;->A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    iget v2, p0, LU2/t;->f:I

    if-ne v1, v2, :cond_0

    iput-object v0, p0, LU2/t;->g:Lu2/i;

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v1, "Flow invariant is violated:\n\t\tFlow was collected in "

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LU2/t;->e:Lu2/i;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ",\n\t\tbut emission happened in "

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ".\n\t\tPlease refer to \'flow\' documentation or use \'flowOn\' instead"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    check-cast v1, LU2/p;

    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "\n            Flow exception transparency is violated:\n                Previous \'emit\' call has thrown exception "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, v1, LU2/p;->e:Ljava/lang/Throwable;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", but then emission attempt of value \'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, "\' has been detected.\n                Emissions from \'catch\' blocks are prohibited in order to avoid unspecified behaviour, \'Flow.catch\' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, LN2/p;->i0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    :goto_0
    iput-object p1, p0, LU2/t;->h:Lu2/d;

    sget-object p1, LU2/v;->a:LU2/u;

    iget-object v0, p0, LU2/t;->d:LT2/g;

    const-string v1, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>"

    invoke-static {v1, v0}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {v0, p2, p0}, LT2/g;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    invoke-static {p1, p2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_3

    const/4 p2, 0x0

    iput-object p2, p0, LU2/t;->h:Lu2/d;

    :cond_3
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    invoke-static {p1}, Lq2/l;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, LU2/p;

    invoke-virtual {p0}, LU2/t;->getContext()Lu2/i;

    move-result-object v2

    invoke-direct {v1, v0, v2}, LU2/p;-><init>(Ljava/lang/Throwable;Lu2/i;)V

    iput-object v1, p0, LU2/t;->g:Lu2/i;

    :cond_0
    iget-object v0, p0, LU2/t;->h:Lu2/d;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, Lu2/d;->resumeWith(Ljava/lang/Object;)V

    :cond_1
    sget-object p1, Lv2/a;->d:Lv2/a;

    return-object p1
.end method

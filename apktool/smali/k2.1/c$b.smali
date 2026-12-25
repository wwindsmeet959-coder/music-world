.class Lk2/c$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/V;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk2/c;-><init>(Ljava/util/Map;Landroidx/lifecycle/V;Lj2/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic a:Lj2/d;

.field final synthetic b:Lk2/c;


# direct methods
.method public constructor <init>(Lk2/c;Lj2/d;)V
    .locals 0

    iput-object p1, p0, Lk2/c$b;->b:Lk2/c;

    iput-object p2, p0, Lk2/c$b;->a:Lj2/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private d(Lh2/d;Ljava/lang/Class;Lr1/c;)Landroidx/lifecycle/T;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroidx/lifecycle/T;",
            ">(",
            "Lh2/d;",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lr1/c;",
            ")TT;"
        }
    .end annotation

    const-class v0, Lk2/c$c;

    invoke-static {p1, v0}, Lf2/a;->a(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lk2/c$c;

    check-cast v1, LT1/n;

    iget-object v1, v1, LT1/n;->a:LT1/m;

    const-string v2, "V1.S2"

    filled-new-array {v2, v1}, [Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-static {v3, v1, v2}, LZ1/E0;->h(I[Ljava/lang/Object;LZ1/b0;)LZ1/E0;

    move-result-object v1

    new-instance v2, Lo2/b;

    invoke-direct {v2, v1}, Lo2/b;-><init>(LZ1/E0;)V

    invoke-virtual {v2, p2}, Lo2/b;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp2/a;

    sget-object v2, Lk2/c;->d:Lr1/b;

    invoke-virtual {p3, v2}, Lr1/c;->a(Lr1/b;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LD2/c;

    invoke-static {p1, v0}, Lf2/a;->a(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lk2/c$c;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p1, LZ1/E0;->j:LZ1/E0;

    invoke-virtual {p1, p2}, LZ1/E0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_2

    if-nez p3, :cond_1

    if-eqz v1, :cond_0

    invoke-interface {v1}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/lifecycle/T;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "Expected the @HiltViewModel-annotated class "

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " to be available in the multi-binding of @HiltViewModelMap but none was found."

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "Found creation callback but class "

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " does not have an assisted factory specified in @HiltViewModel."

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    if-nez v1, :cond_4

    if-eqz p3, :cond_3

    invoke-interface {p3, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/lifecycle/T;

    return-object p1

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "Found @HiltViewModel-annotated class "

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " using @AssistedInject but no creation callback was provided in CreationExtras."

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    new-instance p1, Ljava/lang/AssertionError;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "Found the @HiltViewModel-annotated class "

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " in both the multi-bindings of @HiltViewModelMap and @HiltViewModelAssistedMap."

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw p1
.end method


# virtual methods
.method public c(Ljava/lang/Class;Lr1/c;)Landroidx/lifecycle/T;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroidx/lifecycle/T;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lr1/c;",
            ")TT;"
        }
    .end annotation

    new-instance v0, Lk2/e;

    invoke-direct {v0}, Lk2/e;-><init>()V

    iget-object v1, p0, Lk2/c$b;->a:Lj2/d;

    invoke-static {p2}, Landroidx/lifecycle/N;->d(Lr1/c;)Landroidx/lifecycle/K;

    move-result-object v2

    check-cast v1, LI0/h;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v2, v1, LI0/h;->f:Ljava/lang/Object;

    iput-object v0, v1, LI0/h;->g:Ljava/lang/Object;

    iget-object v2, v1, LI0/h;->f:Ljava/lang/Object;

    check-cast v2, Landroidx/lifecycle/K;

    const-class v3, Landroidx/lifecycle/K;

    invoke-static {v2, v3}, Ld1/L;->e(Ljava/lang/Object;Ljava/lang/Class;)V

    iget-object v2, v1, LI0/h;->g:Ljava/lang/Object;

    check-cast v2, Lg2/c;

    const-class v3, Lg2/c;

    invoke-static {v2, v3}, Ld1/L;->e(Ljava/lang/Object;Ljava/lang/Class;)V

    new-instance v2, LT1/n;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    new-instance v3, LT1/m;

    iget-object v1, v1, LI0/h;->e:Ljava/lang/Object;

    check-cast v1, LT1/l;

    invoke-direct {v3, v1}, LT1/m;-><init>(LT1/l;)V

    iput-object v3, v2, LT1/n;->a:LT1/m;

    invoke-direct {p0, v2, p1, p2}, Lk2/c$b;->d(Lh2/d;Ljava/lang/Class;Lr1/c;)Landroidx/lifecycle/T;

    move-result-object p1

    new-instance p2, Lk2/d;

    invoke-direct {p2, v0}, Lk2/d;-><init>(Lk2/e;)V

    invoke-virtual {p1, p2}, Landroidx/lifecycle/T;->a(Ljava/io/Closeable;)V

    return-object p1
.end method

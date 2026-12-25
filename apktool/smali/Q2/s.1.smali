.class public abstract LQ2/s;
.super Lu2/a;
.source "SourceFile"

# interfaces
.implements Lu2/f;


# static fields
.field public static final e:LQ2/r;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LQ2/r;

    sget-object v1, Lu2/e;->d:Lu2/e;

    new-instance v2, LG1/c;

    const/4 v3, 0x2

    invoke-direct {v2, v3}, LG1/c;-><init>(I)V

    invoke-direct {v0, v1, v2}, LQ2/r;-><init>(Lu2/h;LD2/c;)V

    sput-object v0, LQ2/s;->e:LQ2/r;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    sget-object v0, Lu2/e;->d:Lu2/e;

    invoke-direct {p0, v0}, Lu2/a;-><init>(Lu2/h;)V

    return-void
.end method


# virtual methods
.method public abstract R(Lu2/i;Ljava/lang/Runnable;)V
.end method

.method public S(Lu2/i;Ljava/lang/Runnable;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LQ2/s;->R(Lu2/i;Ljava/lang/Runnable;)V

    return-void
.end method

.method public T(Lu2/i;)Z
    .locals 0

    instance-of p1, p0, LQ2/r0;

    xor-int/lit8 p1, p1, 0x1

    return p1
.end method

.method public U(ILjava/lang/String;)LQ2/s;
    .locals 1

    invoke-static {p1}, LV2/a;->c(I)V

    new-instance v0, LV2/g;

    invoke-direct {v0, p0, p1, p2}, LV2/g;-><init>(LQ2/s;ILjava/lang/String;)V

    return-object v0
.end method

.method public final f(Lu2/h;)Lu2/g;
    .locals 3

    const-string v0, "key"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    instance-of v0, p1, LQ2/r;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    check-cast p1, LQ2/r;

    iget-object v0, p0, Lu2/a;->d:Lu2/h;

    if-eq v0, p1, :cond_0

    iget-object v2, p1, LQ2/r;->e:Lu2/h;

    if-ne v2, v0, :cond_2

    :cond_0
    iget-object p1, p1, LQ2/r;->d:LD2/c;

    invoke-interface {p1, p0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lu2/g;

    if-eqz p1, :cond_2

    move-object v1, p1

    goto :goto_0

    :cond_1
    sget-object v0, Lu2/e;->d:Lu2/e;

    if-ne v0, p1, :cond_2

    move-object v1, p0

    :cond_2
    :goto_0
    return-object v1
.end method

.method public final k(Lu2/h;)Lu2/i;
    .locals 3

    const-string v0, "key"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    instance-of v0, p1, LQ2/r;

    sget-object v1, Lu2/j;->d:Lu2/j;

    if-eqz v0, :cond_2

    check-cast p1, LQ2/r;

    iget-object v0, p0, Lu2/a;->d:Lu2/h;

    if-eq v0, p1, :cond_0

    iget-object v2, p1, LQ2/r;->e:Lu2/h;

    if-ne v2, v0, :cond_1

    :cond_0
    iget-object p1, p1, LQ2/r;->d:LD2/c;

    invoke-interface {p1, p0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lu2/g;

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    move-object v1, p0

    goto :goto_0

    :cond_2
    sget-object v0, Lu2/e;->d:Lu2/e;

    if-ne v0, p1, :cond_1

    :goto_0
    return-object v1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x40

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {p0}, LQ2/y;->i(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

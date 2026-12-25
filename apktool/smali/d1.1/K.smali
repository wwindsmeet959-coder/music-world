.class public Ld1/K;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:Ld1/N;


# instance fields
.field public final a:Ld1/N;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    new-instance v0, Ld1/D;

    invoke-direct {v0}, Ld1/D;-><init>()V

    goto :goto_0

    :cond_0
    const/16 v1, 0x1d

    if-lt v0, v1, :cond_1

    new-instance v0, Ld1/C;

    invoke-direct {v0}, Ld1/C;-><init>()V

    goto :goto_0

    :cond_1
    new-instance v0, Ld1/B;

    invoke-direct {v0}, Ld1/B;-><init>()V

    :goto_0
    invoke-virtual {v0}, Ld1/E;->b()Ld1/N;

    move-result-object v0

    iget-object v0, v0, Ld1/N;->a:Ld1/K;

    invoke-virtual {v0}, Ld1/K;->a()Ld1/N;

    move-result-object v0

    iget-object v0, v0, Ld1/N;->a:Ld1/K;

    invoke-virtual {v0}, Ld1/K;->b()Ld1/N;

    move-result-object v0

    iget-object v0, v0, Ld1/N;->a:Ld1/K;

    invoke-virtual {v0}, Ld1/K;->c()Ld1/N;

    move-result-object v0

    sput-object v0, Ld1/K;->b:Ld1/N;

    return-void
.end method

.method public constructor <init>(Ld1/N;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld1/K;->a:Ld1/N;

    return-void
.end method


# virtual methods
.method public a()Ld1/N;
    .locals 1

    iget-object v0, p0, Ld1/K;->a:Ld1/N;

    return-object v0
.end method

.method public b()Ld1/N;
    .locals 1

    iget-object v0, p0, Ld1/K;->a:Ld1/N;

    return-object v0
.end method

.method public c()Ld1/N;
    .locals 1

    iget-object v0, p0, Ld1/K;->a:Ld1/N;

    return-object v0
.end method

.method public d(Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method public e()Ld1/c;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Ld1/K;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Ld1/K;

    invoke-virtual {p0}, Ld1/K;->n()Z

    move-result v1

    invoke-virtual {p1}, Ld1/K;->n()Z

    move-result v3

    if-ne v1, v3, :cond_2

    invoke-virtual {p0}, Ld1/K;->m()Z

    move-result v1

    invoke-virtual {p1}, Ld1/K;->m()Z

    move-result v3

    if-ne v1, v3, :cond_2

    invoke-virtual {p0}, Ld1/K;->k()LX0/c;

    move-result-object v1

    invoke-virtual {p1}, Ld1/K;->k()LX0/c;

    move-result-object v3

    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {p0}, Ld1/K;->i()LX0/c;

    move-result-object v1

    invoke-virtual {p1}, Ld1/K;->i()LX0/c;

    move-result-object v3

    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {p0}, Ld1/K;->e()Ld1/c;

    move-result-object v1

    invoke-virtual {p1}, Ld1/K;->e()Ld1/c;

    move-result-object p1

    invoke-static {v1, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_0

    :cond_2
    move v0, v2

    :goto_0
    return v0
.end method

.method public f(I)LX0/c;
    .locals 0

    sget-object p1, LX0/c;->e:LX0/c;

    return-object p1
.end method

.method public g(I)LX0/c;
    .locals 1

    and-int/lit8 p1, p1, 0x8

    if-nez p1, :cond_0

    sget-object p1, LX0/c;->e:LX0/c;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Unable to query the maximum insets for IME"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public h()LX0/c;
    .locals 1

    invoke-virtual {p0}, Ld1/K;->k()LX0/c;

    move-result-object v0

    return-object v0
.end method

.method public hashCode()I
    .locals 5

    invoke-virtual {p0}, Ld1/K;->n()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {p0}, Ld1/K;->m()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {p0}, Ld1/K;->k()LX0/c;

    move-result-object v2

    invoke-virtual {p0}, Ld1/K;->i()LX0/c;

    move-result-object v3

    invoke-virtual {p0}, Ld1/K;->e()Ld1/c;

    move-result-object v4

    filled-new-array {v0, v1, v2, v3, v4}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public i()LX0/c;
    .locals 1

    sget-object v0, LX0/c;->e:LX0/c;

    return-object v0
.end method

.method public j()LX0/c;
    .locals 1

    invoke-virtual {p0}, Ld1/K;->k()LX0/c;

    move-result-object v0

    return-object v0
.end method

.method public k()LX0/c;
    .locals 1

    sget-object v0, LX0/c;->e:LX0/c;

    return-object v0
.end method

.method public l()LX0/c;
    .locals 1

    invoke-virtual {p0}, Ld1/K;->k()LX0/c;

    move-result-object v0

    return-object v0
.end method

.method public m()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public n()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public o(I)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public p([LX0/c;)V
    .locals 0

    return-void
.end method

.method public q(Ld1/N;)V
    .locals 0

    return-void
.end method

.method public r(LX0/c;)V
    .locals 0

    return-void
.end method

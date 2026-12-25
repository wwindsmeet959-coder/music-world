.class public final Ls0/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls0/J;
.implements Ls0/o;


# instance fields
.field public final d:LP0/k;

.field public final synthetic e:Ls0/o;


# direct methods
.method public constructor <init>(Ls0/o;LP0/k;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Ls0/q;->d:LP0/k;

    iput-object p1, p0, Ls0/q;->e:Ls0/o;

    return-void
.end method


# virtual methods
.method public final A(F)J
    .locals 2

    iget-object v0, p0, Ls0/q;->e:Ls0/o;

    invoke-interface {v0, p1}, LP0/b;->A(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public final D(J)J
    .locals 1

    iget-object v0, p0, Ls0/q;->e:Ls0/o;

    invoke-interface {v0, p1, p2}, LP0/b;->D(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final E(F)F
    .locals 1

    iget-object v0, p0, Ls0/q;->e:Ls0/o;

    invoke-interface {v0, p1}, LP0/b;->E(F)F

    move-result p1

    return p1
.end method

.method public final L(J)F
    .locals 1

    iget-object v0, p0, Ls0/q;->e:Ls0/o;

    invoke-interface {v0, p1, p2}, LP0/b;->L(J)F

    move-result p1

    return p1
.end method

.method public final S(F)I
    .locals 1

    iget-object v0, p0, Ls0/q;->e:Ls0/o;

    invoke-interface {v0, p1}, LP0/b;->S(F)I

    move-result p1

    return p1
.end method

.method public final Z(J)J
    .locals 1

    iget-object v0, p0, Ls0/q;->e:Ls0/o;

    invoke-interface {v0, p1, p2}, LP0/b;->Z(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final a()F
    .locals 1

    iget-object v0, p0, Ls0/q;->e:Ls0/o;

    invoke-interface {v0}, LP0/b;->a()F

    move-result v0

    return v0
.end method

.method public final c0(J)F
    .locals 1

    iget-object v0, p0, Ls0/q;->e:Ls0/o;

    invoke-interface {v0, p1, p2}, LP0/b;->c0(J)F

    move-result p1

    return p1
.end method

.method public final getLayoutDirection()LP0/k;
    .locals 1

    iget-object v0, p0, Ls0/q;->d:LP0/k;

    return-object v0
.end method

.method public final l0(F)J
    .locals 2

    iget-object v0, p0, Ls0/q;->e:Ls0/o;

    invoke-interface {v0, p1}, LP0/b;->l0(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public final o(IILjava/util/Map;LD2/c;)Ls0/I;
    .locals 1

    const/4 p4, 0x0

    if-gez p1, :cond_0

    move p1, p4

    :cond_0
    if-gez p2, :cond_1

    move p2, p4

    :cond_1
    const/high16 p4, -0x1000000

    and-int v0, p1, p4

    if-nez v0, :cond_2

    and-int/2addr p4, p2

    if-nez p4, :cond_2

    new-instance p4, Ls0/p;

    invoke-direct {p4, p1, p2, p3}, Ls0/p;-><init>(IILjava/util/Map;)V

    return-object p4

    :cond_2
    new-instance p3, Ljava/lang/StringBuilder;

    const-string p4, "Size("

    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " x "

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ") is out of range. Each dimension must be between 0 and 16777215."

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final p()F
    .locals 1

    iget-object v0, p0, Ls0/q;->e:Ls0/o;

    invoke-interface {v0}, LP0/b;->p()F

    move-result v0

    return v0
.end method

.method public final r0(I)F
    .locals 1

    iget-object v0, p0, Ls0/q;->e:Ls0/o;

    invoke-interface {v0, p1}, LP0/b;->r0(I)F

    move-result p1

    return p1
.end method

.method public final s0(F)F
    .locals 1

    iget-object v0, p0, Ls0/q;->e:Ls0/o;

    invoke-interface {v0, p1}, LP0/b;->s0(F)F

    move-result p1

    return p1
.end method

.method public final w()Z
    .locals 1

    iget-object v0, p0, Ls0/q;->e:Ls0/o;

    invoke-interface {v0}, Ls0/o;->w()Z

    move-result v0

    return v0
.end method

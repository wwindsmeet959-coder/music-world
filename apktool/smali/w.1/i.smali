.class public final Lw/i;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lw/a;
.implements Lu0/v;
.implements Lu0/p0;


# static fields
.field public static final s:Lu1/c;


# instance fields
.field public q:Lr/k;

.field public r:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lu1/c;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, Lu1/c;-><init>(I)V

    sput-object v0, Lw/i;->s:Lu1/c;

    return-void
.end method

.method public static final I0(Lw/i;Lu0/Z;LD2/a;)Lb0/d;
    .locals 2

    iget-boolean v0, p0, LV/p;->p:Z

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    iget-boolean v0, p0, Lw/i;->r:Z

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {p0}, Lu0/f;->u(Lu0/m;)Lu0/Z;

    move-result-object p0

    invoke-virtual {p1}, Lu0/Z;->V0()LV/p;

    move-result-object v0

    iget-boolean v0, v0, LV/p;->p:Z

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v1

    :goto_0
    if-nez p1, :cond_3

    goto :goto_1

    :cond_3
    invoke-interface {p2}, LD2/a;->a()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lb0/d;

    if-nez p2, :cond_4

    goto :goto_1

    :cond_4
    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lu0/Z;->u(Ls0/r;Z)Lb0/d;

    move-result-object p0

    iget p1, p0, Lb0/d;->a:F

    iget p0, p0, Lb0/d;->b:F

    invoke-static {p1, p0}, La/a;->P(FF)J

    move-result-wide p0

    invoke-virtual {p2, p0, p1}, Lb0/d;->h(J)Lb0/d;

    move-result-object v1

    :goto_1
    return-object v1
.end method


# virtual methods
.method public final K(Ls0/r;)V
    .locals 0

    const/4 p1, 0x1

    iput-boolean p1, p0, Lw/i;->r:Z

    return-void
.end method

.method public final l()Ljava/lang/Object;
    .locals 1

    sget-object v0, Lw/i;->s:Lu1/c;

    return-object v0
.end method

.method public final p0(Lu0/Z;LD2/a;Lw2/c;)Ljava/lang/Object;
    .locals 7

    new-instance v4, Lh3/e;

    invoke-direct {v4, p0, p1, p2}, Lh3/e;-><init>(Lw/i;Lu0/Z;LD2/a;)V

    new-instance v6, Lw/h;

    const/4 v5, 0x0

    move-object v0, v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v0 .. v5}, Lw/h;-><init>(Lw/i;Lu0/Z;LD2/a;Lh3/e;Lu2/d;)V

    invoke-static {v6, p3}, LQ2/y;->e(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method

.method public final x0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.class public final Lu0/H;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:Lu0/K;

.field public final synthetic f:Lu0/f0;

.field public final synthetic g:J


# direct methods
.method public constructor <init>(Lu0/K;Lu0/f0;J)V
    .locals 0

    iput-object p1, p0, Lu0/H;->e:Lu0/K;

    iput-object p2, p0, Lu0/H;->f:Lu0/f0;

    iput-wide p3, p0, Lu0/H;->g:J

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lu0/H;->e:Lu0/K;

    iget-object v1, v0, Lu0/K;->a:Lu0/D;

    invoke-static {v1}, Lu0/f;->r(Lu0/D;)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lu0/K;->a()Lu0/Z;

    move-result-object v1

    iget-object v1, v1, Lu0/Z;->q:Lu0/Z;

    if-eqz v1, :cond_1

    iget-object v2, v1, Lu0/N;->l:Ls0/E;

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lu0/K;->a()Lu0/Z;

    move-result-object v1

    iget-object v1, v1, Lu0/Z;->q:Lu0/Z;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Lu0/Z;->T0()Lu0/O;

    move-result-object v1

    if-eqz v1, :cond_1

    iget-object v2, v1, Lu0/N;->l:Ls0/E;

    :cond_1
    :goto_0
    if-nez v2, :cond_2

    iget-object v1, p0, Lu0/H;->f:Lu0/f0;

    check-cast v1, Lv0/t;

    invoke-virtual {v1}, Lv0/t;->getPlacementScope()Ls0/P;

    move-result-object v2

    :cond_2
    invoke-virtual {v0}, Lu0/K;->a()Lu0/Z;

    move-result-object v0

    invoke-virtual {v0}, Lu0/Z;->T0()Lu0/O;

    move-result-object v0

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    iget-wide v3, p0, Lu0/H;->g:J

    invoke-static {v2, v0, v3, v4}, Ls0/P;->e(Ls0/P;Ls0/Q;J)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0
.end method

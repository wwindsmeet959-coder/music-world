.class public final LC/f;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:LC/n;

.field public final synthetic f:Z

.field public final synthetic g:Z


# direct methods
.method public constructor <init>(LC/n;ZZ)V
    .locals 0

    iput-object p1, p0, LC/f;->e:LC/n;

    iput-boolean p2, p0, LC/f;->f:Z

    iput-boolean p3, p0, LC/f;->g:Z

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    check-cast p1, LB0/i;

    iget-object v0, p0, LC/f;->e:LC/n;

    invoke-interface {v0}, LC/n;->a()J

    move-result-wide v3

    sget-object v0, LC/E;->c:LB0/t;

    new-instance v7, LC/D;

    iget-boolean v1, p0, LC/f;->f:Z

    if-eqz v1, :cond_0

    sget-object v1, Ly/O;->e:Ly/O;

    :goto_0
    move-object v2, v1

    goto :goto_1

    :cond_0
    sget-object v1, Ly/O;->f:Ly/O;

    goto :goto_0

    :goto_1
    iget-boolean v1, p0, LC/f;->g:Z

    if-eqz v1, :cond_1

    const/4 v1, 0x1

    :goto_2
    move v5, v1

    goto :goto_3

    :cond_1
    const/4 v1, 0x3

    goto :goto_2

    :goto_3
    invoke-static {v3, v4}, La/a;->t0(J)Z

    move-result v6

    move-object v1, v7

    invoke-direct/range {v1 .. v6}, LC/D;-><init>(Ly/O;JIZ)V

    invoke-virtual {p1, v0, v7}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method

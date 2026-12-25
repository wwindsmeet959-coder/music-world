.class public final Lo/e0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:Lo/h0;

.field public final synthetic f:F


# direct methods
.method public constructor <init>(Lo/h0;F)V
    .locals 0

    iput-object p1, p0, Lo/e0;->e:Lo/h0;

    iput p2, p0, Lo/e0;->f:F

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    iget-object p1, p0, Lo/e0;->e:Lo/h0;

    invoke-virtual {p1}, Lo/h0;->g()Z

    move-result v2

    if-nez v2, :cond_4

    iget-object v2, p1, Lo/h0;->g:LJ/h0;

    invoke-virtual {v2}, LJ/h0;->f()J

    move-result-wide v3

    const-wide/high16 v5, -0x8000000000000000L

    cmp-long v3, v3, v5

    if-nez v3, :cond_0

    invoke-virtual {v2, v0, v1}, LJ/h0;->i(J)V

    iget-object v3, p1, Lo/h0;->a:Lo/M;

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v3, v3, Lo/M;->a:LJ/j0;

    invoke-virtual {v3, v4}, LJ/j0;->setValue(Ljava/lang/Object;)V

    :cond_0
    invoke-virtual {v2}, LJ/h0;->f()J

    move-result-wide v2

    sub-long/2addr v0, v2

    const/4 v2, 0x0

    iget v3, p0, Lo/e0;->f:F

    cmpg-float v2, v3, v2

    if-nez v2, :cond_1

    goto :goto_0

    :cond_1
    long-to-double v0, v0

    float-to-double v3, v3

    div-double/2addr v0, v3

    invoke-static {v0, v1}, LG2/a;->I(D)J

    move-result-wide v0

    :goto_0
    iget-object v3, p1, Lo/h0;->b:Lo/h0;

    if-nez v3, :cond_2

    iget-object v3, p1, Lo/h0;->f:LJ/h0;

    invoke-virtual {v3, v0, v1}, LJ/h0;->i(J)V

    :cond_2
    if-nez v2, :cond_3

    const/4 v2, 0x1

    goto :goto_1

    :cond_3
    const/4 v2, 0x0

    :goto_1
    invoke-virtual {p1, v0, v1, v2}, Lo/h0;->h(JZ)V

    :cond_4
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method

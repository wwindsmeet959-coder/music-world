.class public final Li0/D;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Li0/E;


# direct methods
.method public synthetic constructor <init>(Li0/E;I)V
    .locals 0

    iput p2, p0, Li0/D;->e:I

    iput-object p1, p0, Li0/D;->f:Li0/E;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, Li0/D;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Le0/d;

    iget-object v0, p0, Li0/D;->f:Li0/E;

    iget-object v1, v0, Li0/E;->b:Li0/c;

    iget v2, v0, Li0/E;->k:F

    iget v0, v0, Li0/E;->l:F

    invoke-interface {p1}, Le0/d;->I()LI0/h;

    move-result-object v3

    invoke-virtual {v3}, LI0/h;->o()J

    move-result-wide v4

    invoke-virtual {v3}, LI0/h;->j()Lc0/r;

    move-result-object v6

    invoke-interface {v6}, Lc0/r;->n()V

    :try_start_0
    iget-object v6, v3, LI0/h;->e:Ljava/lang/Object;

    check-cast v6, LA/G;

    const-wide/16 v7, 0x0

    invoke-virtual {v6, v2, v0, v7, v8}, LA/G;->x(FFJ)V

    invoke-virtual {v1, p1}, Li0/c;->a(Le0/d;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v3, v4, v5}, Lm0/a;->j(LI0/h;J)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :catchall_0
    move-exception p1

    invoke-static {v3, v4, v5}, Lm0/a;->j(LI0/h;J)V

    throw p1

    :pswitch_0
    check-cast p1, Li0/C;

    const/4 p1, 0x1

    iget-object v0, p0, Li0/D;->f:Li0/E;

    iput-boolean p1, v0, Li0/E;->d:Z

    iget-object p1, v0, Li0/E;->f:LE2/m;

    invoke-interface {p1}, LD2/a;->a()Ljava/lang/Object;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

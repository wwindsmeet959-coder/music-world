.class public final LT/b;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LD2/c;


# direct methods
.method public synthetic constructor <init>(ILD2/c;)V
    .locals 0

    iput p1, p0, LT/b;->e:I

    iput-object p2, p0, LT/b;->f:LD2/c;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, LT/b;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LP0/j;

    iget-wide v0, p1, LP0/j;->a:J

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    long-to-int p1, v0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iget-object v0, p0, LT/b;->f:LD2/c;

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    const/4 v0, 0x0

    invoke-static {v0, p1}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide v0

    new-instance p1, LP0/h;

    invoke-direct {p1, v0, v1}, LP0/h;-><init>(J)V

    return-object p1

    :pswitch_0
    check-cast p1, LP0/j;

    iget-wide v0, p1, LP0/j;->a:J

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    long-to-int p1, v0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iget-object v0, p0, LT/b;->f:LD2/c;

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    const/4 v0, 0x0

    invoke-static {v0, p1}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide v0

    new-instance p1, LP0/h;

    invoke-direct {p1, v0, v1}, LP0/h;-><init>(J)V

    return-object p1

    :pswitch_1
    check-cast p1, LT/n;

    sget-object v0, LT/p;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget v1, LT/p;->d:I

    add-int/lit8 v2, v1, 0x1

    sput v2, LT/p;->d:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    iget-object v0, p0, LT/b;->f:LD2/c;

    new-instance v2, LT/g;

    invoke-direct {v2, v1, p1, v0}, LT/g;-><init>(ILT/n;LD2/c;)V

    return-object v2

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

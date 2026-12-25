.class public final LT/a;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LD2/c;

.field public final synthetic g:LD2/c;


# direct methods
.method public synthetic constructor <init>(LD2/c;LD2/c;I)V
    .locals 0

    iput p3, p0, LT/a;->e:I

    iput-object p1, p0, LT/a;->f:LD2/c;

    iput-object p2, p0, LT/a;->g:LD2/c;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, LT/a;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LT/a;->f:LD2/c;

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LT/a;->g:LD2/c;

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    iget-object v0, p0, LT/a;->f:LD2/c;

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LT/a;->g:LD2/c;

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, Lq2/y;->a:Lq2/y;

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

    iget-object v0, p0, LT/a;->f:LD2/c;

    iget-object v2, p0, LT/a;->g:LD2/c;

    new-instance v3, LT/d;

    invoke-direct {v3, v1, p1, v0, v2}, LT/d;-><init>(ILT/n;LD2/c;LD2/c;)V

    return-object v3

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

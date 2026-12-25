.class public final synthetic LV1/J1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lv0/W;


# direct methods
.method public synthetic constructor <init>(Lv0/W;I)V
    .locals 0

    iput p2, p0, LV1/J1;->d:I

    iput-object p1, p0, LV1/J1;->e:Lv0/W;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LV1/J1;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LV1/J1;->e:Lv0/W;

    check-cast p1, Ljava/lang/String;

    const-string v1, "url"

    invoke-static {v1, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :try_start_0
    invoke-virtual {v0, p1}, Lv0/W;->a(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    iget-object v0, p0, LV1/J1;->e:Lv0/W;

    check-cast p1, Ljava/lang/String;

    const-string v1, "url"

    invoke-static {v1, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :try_start_1
    invoke-virtual {v0, p1}, Lv0/W;->a(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

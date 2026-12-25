.class public final synthetic LS2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p3, p0, LS2/b;->d:I

    iput-object p1, p0, LS2/b;->e:Ljava/lang/Object;

    iput-object p2, p0, LS2/b;->f:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LS2/b;->d:I

    check-cast p1, Ljava/lang/Throwable;

    packed-switch v0, :pswitch_data_0

    check-cast p2, Lq2/y;

    check-cast p3, Lu2/i;

    sget-object p1, LY2/c;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    iget-object p2, p0, LS2/b;->f:Ljava/lang/Object;

    check-cast p2, LY2/b;

    iget-object p3, p2, LY2/b;->e:Ljava/lang/Object;

    iget-object v0, p0, LS2/b;->e:Ljava/lang/Object;

    check-cast v0, LY2/c;

    invoke-virtual {p1, v0, p3}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object p1, p2, LY2/b;->e:Ljava/lang/Object;

    invoke-virtual {v0, p1}, LY2/c;->e(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p3, Lu2/i;

    iget-object p1, p0, LS2/b;->e:Ljava/lang/Object;

    check-cast p1, LD2/c;

    iget-object p2, p0, LS2/b;->f:Ljava/lang/Object;

    invoke-static {p1, p2, p3}, LV2/a;->a(LD2/c;Ljava/lang/Object;Lu2/i;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

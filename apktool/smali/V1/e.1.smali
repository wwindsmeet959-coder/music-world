.class public final synthetic LV1/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LV1/e;->d:I

    iput-object p3, p0, LV1/e;->f:Ljava/lang/Object;

    iput-object p4, p0, LV1/e;->g:Ljava/lang/Object;

    iput p1, p0, LV1/e;->e:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;LD2/a;I)V
    .locals 1

    .line 2
    const/4 v0, 0x2

    iput v0, p0, LV1/e;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/e;->g:Ljava/lang/Object;

    iput-object p2, p0, LV1/e;->f:Ljava/lang/Object;

    iput p3, p0, LV1/e;->e:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LV1/e;->d:I

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p2, p0, LV1/e;->e:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/e;->g:Ljava/lang/Object;

    check-cast v0, LR/a;

    iget-object v1, p0, LV1/e;->f:Ljava/lang/Object;

    check-cast v1, Lcom/ar/music/app/data/Settings;

    invoke-static {v1, v0, p1, p2}, LW1/c;->a(Lcom/ar/music/app/data/Settings;LR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p2, p0, LV1/e;->e:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/e;->g:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, LV1/e;->f:Ljava/lang/Object;

    check-cast v1, LD2/a;

    invoke-static {v0, v1, p1, p2}, LV1/g4;->c(Ljava/lang/String;LD2/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p2, p0, LV1/e;->e:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/e;->f:Ljava/lang/Object;

    check-cast v0, LD2/a;

    iget-object v1, p0, LV1/e;->g:Ljava/lang/Object;

    check-cast v1, LV/q;

    invoke-static {v0, v1, p1, p2}, LV1/C0;->d(LD2/a;LV/q;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p2, p0, LV1/e;->e:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/e;->f:Ljava/lang/Object;

    check-cast v0, LV1/Q0;

    iget-object v1, p0, LV1/e;->g:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1, p1, p2}, LV1/q;->g(LV1/Q0;Ljava/lang/String;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

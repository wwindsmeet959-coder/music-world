.class public final synthetic LV1/R3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lq2/e;

.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Lq2/e;II)V
    .locals 0

    iput p5, p0, LV1/R3;->d:I

    iput-object p1, p0, LV1/R3;->g:Ljava/lang/Object;

    iput-object p2, p0, LV1/R3;->h:Ljava/lang/Object;

    iput-object p3, p0, LV1/R3;->e:Lq2/e;

    iput p4, p0, LV1/R3;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LV1/R3;->d:I

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p2, p0, LV1/R3;->f:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/R3;->g:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object v1, p0, LV1/R3;->h:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LV1/R3;->e:Lq2/e;

    check-cast v2, LD2/c;

    invoke-static {v0, v1, v2, p1, p2}, LV1/g4;->d(Ljava/util/List;Ljava/lang/String;LD2/c;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p2, p0, LV1/R3;->f:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/R3;->g:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, LV1/R3;->h:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LV1/R3;->e:Lq2/e;

    check-cast v2, LR/a;

    invoke-static {v0, v1, v2, p1, p2}, LV1/g4;->e(Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p2, p0, LV1/R3;->f:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/R3;->g:Ljava/lang/Object;

    check-cast v0, Li0/f;

    iget-object v1, p0, LV1/R3;->h:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LV1/R3;->e:Lq2/e;

    check-cast v2, LD2/a;

    invoke-static {v0, v1, v2, p1, p2}, LV1/V3;->e(Li0/f;Ljava/lang/String;LD2/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p2, p0, LV1/R3;->f:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/R3;->h:Ljava/lang/Object;

    check-cast v0, LV/q;

    iget-object v1, p0, LV1/R3;->e:Lq2/e;

    check-cast v1, LD2/a;

    iget-object v2, p0, LV1/R3;->g:Ljava/lang/Object;

    check-cast v2, Lcom/ar/music/app/data/MoodDef;

    invoke-static {v2, v0, v1, p1, p2}, LV1/V3;->a(Lcom/ar/music/app/data/MoodDef;LV/q;LD2/a;LJ/p;I)V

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

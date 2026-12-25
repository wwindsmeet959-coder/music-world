.class public final synthetic LV1/j0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Z

.field public final synthetic f:LV/q;

.field public final synthetic g:I

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/ar/music/app/data/LyricsDoc;ZLV/q;I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LV1/j0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/j0;->h:Ljava/lang/Object;

    iput-boolean p2, p0, LV1/j0;->e:Z

    iput-object p3, p0, LV1/j0;->f:LV/q;

    iput p4, p0, LV1/j0;->g:I

    return-void
.end method

.method public synthetic constructor <init>(ZLD2/c;LV/q;I)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LV1/j0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LV1/j0;->e:Z

    iput-object p2, p0, LV1/j0;->h:Ljava/lang/Object;

    iput-object p3, p0, LV1/j0;->f:LV/q;

    iput p4, p0, LV1/j0;->g:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LV1/j0;->d:I

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    packed-switch v0, :pswitch_data_0

    iget p2, p0, LV1/j0;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-boolean v0, p0, LV1/j0;->e:Z

    iget-object v1, p0, LV1/j0;->f:LV/q;

    iget-object v2, p0, LV1/j0;->h:Ljava/lang/Object;

    check-cast v2, Lcom/ar/music/app/data/LyricsDoc;

    invoke-static {v2, v0, v1, p1, p2}, La/a;->Q(Lcom/ar/music/app/data/LyricsDoc;ZLV/q;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    iget p2, p0, LV1/j0;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/j0;->h:Ljava/lang/Object;

    check-cast v0, LD2/c;

    iget-object v1, p0, LV1/j0;->f:LV/q;

    iget-boolean v2, p0, LV1/j0;->e:Z

    invoke-static {v2, v0, v1, p1, p2}, LV1/C0;->n(ZLD2/c;LV/q;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

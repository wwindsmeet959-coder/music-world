.class public final Ld/c;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Z

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LD2/a;Z)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Ld/c;->e:I

    .line 1
    iput-boolean p2, p0, Ld/c;->f:Z

    check-cast p1, LE2/m;

    iput-object p1, p0, Ld/c;->g:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Ld/e;Z)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Ld/c;->e:I

    .line 2
    iput-object p1, p0, Ld/c;->g:Ljava/lang/Object;

    iput-boolean p2, p0, Ld/c;->f:Z

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    iget v0, p0, Ld/c;->e:I

    packed-switch v0, :pswitch_data_0

    iget-boolean v0, p0, Ld/c;->f:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Ld/c;->g:Ljava/lang/Object;

    check-cast v0, LE2/m;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    :cond_0
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget-object v0, p0, Ld/c;->g:Ljava/lang/Object;

    check-cast v0, Ld/e;

    iget-boolean v1, p0, Ld/c;->f:Z

    iput-boolean v1, v0, Ld/e;->a:Z

    iget-object v0, v0, Ld/e;->c:LE2/j;

    if-eqz v0, :cond_1

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    :cond_1
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

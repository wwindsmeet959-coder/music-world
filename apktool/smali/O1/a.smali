.class public final synthetic LO1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LO1/b;


# direct methods
.method public synthetic constructor <init>(LO1/b;I)V
    .locals 0

    iput p2, p0, LO1/a;->d:I

    iput-object p1, p0, LO1/a;->e:LO1/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, LO1/a;->e:LO1/b;

    iget v1, p0, LO1/a;->d:I

    packed-switch v1, :pswitch_data_0

    iget-object v0, v0, LO1/b;->f:Lh3/m;

    const-string v1, "Content-Type"

    invoke-virtual {v0, v1}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    sget-object v2, Lh3/q;->c:Ljava/util/regex/Pattern;

    :try_start_0
    invoke-static {v0}, Lr2/x;->i(Ljava/lang/String;)Lh3/q;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    return-object v1

    :pswitch_0
    sget-object v1, Lh3/c;->n:Lh3/c;

    iget-object v0, v0, LO1/b;->f:Lh3/m;

    invoke-static {v0}, Ld1/d;->m(Lh3/m;)Lh3/c;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

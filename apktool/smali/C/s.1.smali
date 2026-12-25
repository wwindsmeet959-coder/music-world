.class public final LC/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LC/k;


# static fields
.field public static final b:LC/s;

.field public static final c:LC/s;

.field public static final d:LC/r;

.field public static final e:LC/r;

.field public static final f:LC/r;

.field public static final g:LC/r;


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, LC/s;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LC/s;-><init>(I)V

    sput-object v0, LC/s;->b:LC/s;

    new-instance v0, LC/s;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LC/s;-><init>(I)V

    sput-object v0, LC/s;->c:LC/s;

    new-instance v0, LC/r;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LC/r;-><init>(I)V

    sput-object v0, LC/s;->d:LC/r;

    new-instance v0, LC/r;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LC/r;-><init>(I)V

    sput-object v0, LC/s;->e:LC/r;

    new-instance v0, LC/r;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LC/r;-><init>(I)V

    sput-object v0, LC/s;->f:LC/r;

    new-instance v0, LC/r;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LC/r;-><init>(I)V

    sput-object v0, LC/s;->g:LC/r;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LC/s;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(LC/o;I)J
    .locals 1

    iget v0, p0, LC/s;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object p1, p1, LC/o;->e:Ljava/lang/Object;

    check-cast p1, LD0/G;

    invoke-virtual {p1, p2}, LD0/G;->k(I)J

    move-result-wide p1

    return-wide p1

    :pswitch_0
    iget-object p1, p1, LC/o;->e:Ljava/lang/Object;

    check-cast p1, LD0/G;

    iget-object p1, p1, LD0/G;->a:LD0/F;

    iget-object p1, p1, LD0/F;->a:LD0/g;

    iget-object p1, p1, LD0/g;->a:Ljava/lang/String;

    invoke-static {p1, p2}, Ly/X;->r(Ljava/lang/CharSequence;I)I

    move-result v0

    invoke-static {p1, p2}, Ly/X;->q(Ljava/lang/CharSequence;I)I

    move-result p1

    invoke-static {v0, p1}, Lm0/d;->p(II)J

    move-result-wide p1

    return-wide p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

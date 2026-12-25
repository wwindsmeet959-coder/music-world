.class public final LF1/i;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LF1/l;

.field public e:LP1/a;

.field public f:LP1/i;

.field public g:LF1/c;

.field public h:Landroid/graphics/Bitmap;

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LF1/l;

.field public k:I


# direct methods
.method public constructor <init>(LF1/l;Lw2/c;)V
    .locals 0

    iput-object p1, p0, LF1/i;->j:LF1/l;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, LF1/i;->i:Ljava/lang/Object;

    iget p1, p0, LF1/i;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LF1/i;->k:I

    const/4 p1, 0x0

    iget-object v0, p0, LF1/i;->j:LF1/l;

    const/4 v1, 0x0

    invoke-static {v0, v1, p1, p0}, LF1/l;->a(LF1/l;LP1/i;ILw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

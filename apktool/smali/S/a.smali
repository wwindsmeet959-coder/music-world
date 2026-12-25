.class public final LS/a;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:LS/b;

.field public final synthetic f:LS/n;

.field public final synthetic g:LS/k;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:[Ljava/lang/Object;


# direct methods
.method public constructor <init>(LS/b;LS/n;LS/k;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)V
    .locals 0

    iput-object p1, p0, LS/a;->e:LS/b;

    iput-object p2, p0, LS/a;->f:LS/n;

    iput-object p3, p0, LS/a;->g:LS/k;

    iput-object p4, p0, LS/a;->h:Ljava/lang/String;

    iput-object p5, p0, LS/a;->i:Ljava/lang/Object;

    iput-object p6, p0, LS/a;->j:[Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, LS/a;->e:LS/b;

    iget-object v1, v0, LS/b;->e:LS/k;

    iget-object v2, p0, LS/a;->g:LS/k;

    const/4 v3, 0x1

    if-eq v1, v2, :cond_0

    iput-object v2, v0, LS/b;->e:LS/k;

    move v1, v3

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iget-object v2, v0, LS/b;->f:Ljava/lang/String;

    iget-object v4, p0, LS/a;->h:Ljava/lang/String;

    invoke-static {v2, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    iput-object v4, v0, LS/b;->f:Ljava/lang/String;

    goto :goto_1

    :cond_1
    move v3, v1

    :goto_1
    iget-object v1, p0, LS/a;->f:LS/n;

    iput-object v1, v0, LS/b;->d:LS/n;

    iget-object v1, p0, LS/a;->i:Ljava/lang/Object;

    iput-object v1, v0, LS/b;->g:Ljava/lang/Object;

    iget-object v1, p0, LS/a;->j:[Ljava/lang/Object;

    iput-object v1, v0, LS/b;->h:[Ljava/lang/Object;

    iget-object v1, v0, LS/b;->i:LI0/h;

    if-eqz v1, :cond_2

    if-eqz v3, :cond_2

    invoke-virtual {v1}, LI0/h;->A()V

    const/4 v1, 0x0

    iput-object v1, v0, LS/b;->i:LI0/h;

    invoke-virtual {v0}, LS/b;->b()V

    :cond_2
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0
.end method

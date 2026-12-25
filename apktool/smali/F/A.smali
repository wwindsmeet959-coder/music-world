.class public final LF/A;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# static fields
.field public static final e:LF/A;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LF/A;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LE2/m;-><init>(I)V

    sput-object v0, LF/A;->e:LF/A;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 1

    sget-object v0, LF/e;->a:LF/e;

    return-object v0
.end method
